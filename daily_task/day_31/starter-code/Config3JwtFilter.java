// INTENTIONALLY INSECURE TRAINING SAMPLE — DO NOT USE IN PRODUCTION
@Component
public class JwtFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String token = request.getHeader("Authorization");

        System.out.println("Token: " + token);

        if (token != null) {
            // Validate token here
        }

        filterChain.doFilter(request, response);
    }
}
