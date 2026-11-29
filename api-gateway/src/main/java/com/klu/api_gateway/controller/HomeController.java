package com.klu.api_gateway.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
public class HomeController {

    @GetMapping(value = "/", produces = MediaType.TEXT_HTML_VALUE)
    public Mono<String> homeHtml() {
        String html = """
            <!DOCTYPE html>
            <html lang="en">
            <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <title>SwiftDispatch Logistics | API Gateway</title>
                <style>
                    body {
                        font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, Helvetica, Arial, sans-serif;
                        background: #0d1117;
                        color: #c9d1d9;
                        display: flex;
                        justify-content: center;
                        align-items: center;
                        min-height: 100vh;
                        margin: 0;
                        padding: 20px;
                        box-sizing: border-box;
                    }
                    .card {
                        background: #161b22;
                        border: 1px solid #30363d;
                        border-radius: 12px;
                        max-width: 650px;
                        width: 100%;
                        padding: 32px;
                        box-shadow: 0 10px 30px rgba(0,0,0,0.5);
                    }
                    .badge {
                        background: #238636;
                        color: #fff;
                        padding: 4px 10px;
                        border-radius: 20px;
                        font-size: 13px;
                        font-weight: 600;
                        display: inline-flex;
                        align-items: center;
                        gap: 6px;
                    }
                    .badge::before {
                        content: "";
                        width: 8px;
                        height: 8px;
                        background: #3fb950;
                        border-radius: 50%;
                    }
                    h1 { color: #f0f6fc; margin: 16px 0 8px 0; font-size: 26px; }
                    p { color: #8b949e; line-height: 1.6; margin: 8px 0; }
                    .routes {
                        margin-top: 24px;
                        background: #0d1117;
                        border-radius: 8px;
                        border: 1px solid #21262d;
                        padding: 16px;
                    }
                    .route-item {
                        display: flex;
                        justify-content: space-between;
                        padding: 10px 0;
                        border-bottom: 1px solid #21262d;
                        font-size: 14px;
                    }
                    .route-item:last-child { border-bottom: none; }
                    .route-path { color: #58a6ff; font-family: monospace; font-weight: 600; }
                    .route-target { color: #8b949e; }
                    .links { margin-top: 24px; display: flex; gap: 12px; flex-wrap: wrap; }
                    .btn {
                        background: #21262d;
                        color: #58a6ff;
                        text-decoration: none;
                        padding: 10px 18px;
                        border-radius: 6px;
                        border: 1px solid #30363d;
                        font-size: 14px;
                        font-weight: 500;
                        transition: all 0.2s;
                    }
                    .btn:hover { background: #30363d; border-color: #8b949e; }
                </style>
            </head>
            <body>
                <div class="card">
                    <span class="badge">API Gateway Live</span>
                    <h1>SwiftDispatch Logistics Platform</h1>
                    <p><strong>PS013:</strong> Real-Time Logistics Telemetry &amp; Courier Tracking Platform</p>
                    <p>Spring Cloud Gateway reverse proxy with JWT security perimeter active.</p>
                    <div class="routes">
                        <div class="route-item">
                            <span class="route-path">/api/auth/**</span>
                            <span class="route-target">Auth Service (JWT &amp; Users)</span>
                        </div>
                        <div class="route-item">
                            <span class="route-path">/api/shipments/**</span>
                            <span class="route-target">Shipment Service (CRUD)</span>
                        </div>
                        <div class="route-item">
                            <span class="route-path">/api/tracking/**</span>
                            <span class="route-target">Telemetry &amp; Tracking Events</span>
                        </div>
                        <div class="route-item">
                            <span class="route-path">/api/notifications/**</span>
                            <span class="route-target">Notification Service</span>
                        </div>
                    </div>
                    <div class="links">
                        <a href="/actuator/health" class="btn">Health Check</a>
                        <a href="/actuator/gateway/routes" class="btn">Gateway Routes</a>
                        <a href="https://github.com/2400031249Gowtham/Shipment-logistics" target="_blank" class="btn">GitHub Repository</a>
                    </div>
                </div>
            </body>
            </html>
            """;
        return Mono.just(html);
    }

    @GetMapping(value = "/", produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<Map<String, Object>> homeJson() {
        return Mono.just(Map.of(
                "service", "SwiftDispatch Logistics API Gateway",
                "status", "UP",
                "project", "PS013 - Real-Time Logistics Telemetry & Courier Tracking Platform",
                "health", "/actuator/health",
                "routes", "/actuator/gateway/routes"
        ));
    }
}
