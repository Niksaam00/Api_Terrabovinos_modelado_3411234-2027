package com.terrabovino.backend.config;

import java.io.IOException;
import java.util.Set;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/** Sesion compartida entre las vistas y los endpoints REST existentes. */
@Component
public class ApiSessionFilter extends OncePerRequestFilter {
    private final JdbcTemplate db;
    private static final Set<String> PUBLIC = Set.of("/api/v1/auth/login", "/api/v1/auth/registro");
    public ApiSessionFilter(JdbcTemplate db) { this.db = db; }
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws ServletException, IOException {
        String p = request.getServletPath();
        if (!p.startsWith("/api/")) {
            if (p.endsWith(".html") || p.equals("/login") || p.equals("/registro")) response.setHeader("Cache-Control", "no-store");
            chain.doFilter(request, response); return;
        }
        response.setHeader("Cache-Control", "no-store");
        String origin = request.getHeader("Origin");
        String scheme = request.getScheme(); int port = request.getServerPort();
        String expected = scheme + "://" + request.getServerName() + ((port == 80 && scheme.equals("http")) || (port == 443 && scheme.equals("https")) ? "" : ":" + port);
        if (origin != null && !origin.equals(expected)) { reject(response, 403, "Origen no permitido"); return; }
        if (PUBLIC.contains(p) && "POST".equals(request.getMethod())) { chain.doFilter(request, response); return; }
        HttpSession s = request.getSession(false);
        Object id = s == null ? null : s.getAttribute("tbUsuarioId");
        if (id == null || db.queryForObject("SELECT COUNT(*) FROM usuarios WHERE id=? AND estado='Activo'", Integer.class, id) == 0) {
            if(s != null) s.invalidate(); reject(response, 401, "Inicia sesion primero"); return;
        }
        chain.doFilter(request, response);
    }
    private static void reject(HttpServletResponse response, int status, String msg) throws IOException {
        response.setStatus(status); response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write("{\"message\":\"" + msg + "\"}");
    }
}
