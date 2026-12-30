package xss;

import java.io.File;
import java.io.IOException;

import jakarta.servlet.ServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ServletRequestParameter {
    public void servletWriter(ServletRequest request, HttpServletResponse response) throws IOException {
        response.getWriter().println(request.getParameter("foo"));
    }

    public void httpHeader(ServletRequest request, HttpServletResponse response) {
        response.setHeader("foo", request.getParameter("foo"));
    }

    public void path(ServletRequest request) {
        new File(request.getParameter("path")).delete();
    }

    public void notAParameter(ServletRequest request, HttpServletResponse response) throws IOException {
        response.getWriter().println(request.getCharacterEncoding());
        response.setHeader("foo", request.getServerName());
        new File(request.getProtocol()).delete();
    }
}
