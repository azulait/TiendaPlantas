package api_bbd.bunker.controller;

import api_bbd.bunker.model.Usuario;
import api_bbd.bunker.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/usuario")
@CrossOrigin(origins = "*")
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    // GET: Obtener todos los usuarios
    @GetMapping
    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    // POST: Crear usuario
    @PostMapping
    public Usuario crearUsuario(@RequestBody Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    // POST: Registro normal
    @PostMapping("/registro")
    public ResponseEntity<?> registrar(@RequestBody Usuario nuevoUsuario) {
        if (usuarioRepository.findByEmail(nuevoUsuario.getEmail()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("message", "Este correo ya está registrado."));
        }
        nuevoUsuario.setEsAdmin(false);
        Usuario guardado = usuarioRepository.save(nuevoUsuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }

    // POST: Inicio de sesión con correo y contraseña
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credenciales) {
        String email = credenciales.get("email");
        String password = credenciales.get("password");

        Optional<Usuario> usuarioOpt = usuarioRepository.findByEmail(email);

        if (usuarioOpt.isEmpty() || usuarioOpt.get().getPassword() == null
                || !usuarioOpt.get().getPassword().equals(password)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Correo o contraseña incorrectos."));
        }

        return ResponseEntity.ok(usuarioOpt.get());
    }

    // POST: Inicio de sesión o registro automático con Google
    @PostMapping("/google")
    public ResponseEntity<Usuario> loginGoogle(@RequestBody Usuario datosGoogle) {
        Optional<Usuario> existente = usuarioRepository.findByEmail(datosGoogle.getEmail());

        if (existente.isPresent()) {
            return ResponseEntity.ok(existente.get());
        }

        datosGoogle.setEsAdmin(false);
        datosGoogle.setPassword("");
        Usuario guardado = usuarioRepository.save(datosGoogle);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }

    // PUT: Actualizar datos desde Perfil.jsx
    @PutMapping("/{id}")
    public ResponseEntity<Usuario> actualizarUsuario(@PathVariable Long id, @RequestBody Usuario datosNuevos) {
        return usuarioRepository.findById(id)
                .map(u -> {
                    if (datosNuevos.getNombre() != null) u.setNombre(datosNuevos.getNombre());
                    if (datosNuevos.getEmail() != null) u.setEmail(datosNuevos.getEmail());
                    if (datosNuevos.getPassword() != null) u.setPassword(datosNuevos.getPassword());
                    if (datosNuevos.getAvatar() != null) u.setAvatar(datosNuevos.getAvatar());
                    if (datosNuevos.getEsAdmin() != null) u.setEsAdmin(datosNuevos.getEsAdmin());
                    if (datosNuevos.getTelefono() != null) u.setTelefono(datosNuevos.getTelefono());
                    if (datosNuevos.getRegion() != null) u.setRegion(datosNuevos.getRegion());
                    if (datosNuevos.getComuna() != null) u.setComuna(datosNuevos.getComuna());
                    return ResponseEntity.ok(usuarioRepository.save(u));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE: Eliminar usuario
    @DeleteMapping("/{id}")
    public void eliminarUsuario(@PathVariable Long id) {
        usuarioRepository.deleteById(id);
    }
}