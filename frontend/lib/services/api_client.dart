import 'dart:convert';
import 'package:http/http.dart' as http;

class ApiClient {
  // For Flutter web running locally
  static const String baseUrl = 'http://localhost:8080';

  static String? _authToken;

  static void setAuthToken(String? token) {
    _authToken = token;
  }

  static Map<String, String> _baseHeaders([Map<String, String>? headers]) {
    final map = <String, String>{
      'Content-Type': 'application/json',
      ...?headers,
    };
    if (_authToken != null && _authToken!.isNotEmpty) {
      map['Authorization'] = 'Bearer $_authToken';
    }
    return map;
  }

  static Future<http.Response> get(
    String path, {
    Map<String, String>? headers,
  }) {
    return http.get(Uri.parse('$baseUrl$path'), headers: _baseHeaders(headers));
  }

  static Future<http.Response> post(
    String path, {
    Map<String, String>? headers,
    Object? body,
  }) {
    return http.post(
      Uri.parse('$baseUrl$path'),
      headers: _baseHeaders(headers),
      body: body is String ? body : jsonEncode(body),
    );
  }

  static Future<http.Response> put(
    String path, {
    Map<String, String>? headers,
    Object? body,
  }) {
    return http.put(
      Uri.parse('$baseUrl$path'),
      headers: _baseHeaders(headers),
      body: body is String ? body : jsonEncode(body),
    );
  }

  static Future<http.Response> delete(
    String path, {
    Map<String, String>? headers,
  }) {
    return http.delete(
      Uri.parse('$baseUrl$path'),
      headers: _baseHeaders(headers),
    );
  }
}

