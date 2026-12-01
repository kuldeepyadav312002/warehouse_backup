//import io.jsonwebtoken.Claims;
//
//
//public String validateTokenAndGetPhone(String token) {
//    Claims claims = Jws.parserBuilder()
//            .setSigningKey(key)
//            .build()
//            .parseClaimsJws(token)
//            .getBody();
//
//    return claims.getSubject();  // phone number stored in token
//}
