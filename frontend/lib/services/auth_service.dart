import 'dart:convert';
import 'package:shared_preferences/shared_preferences.dart';
import 'package:http/http.dart' as http;
import 'api_client.dart';

class AuthService {
  static const _tokenKey = 'auth_token';
  static const _usernameKey = 'auth_username';
  static const _roleKey = 'auth_role';
  static const _expiresInKey = 'auth_expires_in';

  static Future<bool> login({required String username, required String password}) async {
    final response = await ApiClient.post(
      '/api/auth/login',
      body: {
        'username': username,
        'password': password,
      },
    );
    if (response.statusCode == 200) {
      final Map<String, dynamic> json = jsonDecode(response.body) as Map<String, dynamic>;
      final token = json['token'] as String?;
      if (token == null || token.isEmpty) return false;

      final prefs = await SharedPreferences.getInstance();
      await prefs.setString(_tokenKey, token);
      await prefs.setString(_usernameKey, (json['username'] ?? '') as String);
      await prefs.setString(_roleKey, (json['role'] ?? '') as String);
      await prefs.setInt(_expiresInKey, (json['expiresIn'] ?? 0) as int);

      ApiClient.setAuthToken(token);
      return true;
    }
    return false;
  }

  static Future<void> loadToken() async {
    final prefs = await SharedPreferences.getInstance();
    final token = prefs.getString(_tokenKey);
    ApiClient.setAuthToken(token);
  }

  static Future<void> logout() async {
    final prefs = await SharedPreferences.getInstance();
    await prefs.remove(_tokenKey);
    await prefs.remove(_usernameKey);
    await prefs.remove(_roleKey);
    await prefs.remove(_expiresInKey);
    ApiClient.setAuthToken(null);
  }
}

