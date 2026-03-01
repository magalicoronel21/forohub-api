package com.aluracursos.forohub.infra.security;

import com.aluracursos.forohub.domain.usuario.DatosAutenticacionUsuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
public class AutenticacionController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private TokenService tokenService;

    @PostMapping
    public ResponseEntity<?> autenticar(@RequestBody DatosAutenticacionUsuario datos) {

        var authenticationToken = new UsernamePasswordAuthenticationToken(
                datos.login(),
                datos.password()
        );

        var authentication = authenticationManager.authenticate(authenticationToken);

        var tokenJWT = tokenService.generarToken(datos.login());

        return ResponseEntity.ok(tokenJWT);
    }
}
