                    ## Diagrama UML



```mermaid
classDiagram

class Usuario {
    <<abstract>>
    -String nombre
    -String apellido
    -String email
    -String contraseña
    -String paisDeNacimiento

    +getNombre() String
    +getApellido() String
    +getEmail() String
    +getContraseña() String
    +getPaisDeNacimiento() String
    +getTipoUsuario() String
}

class Administrador {
    -String tipo

    +getTipo() String
    +getTipoUsuario() String
}

class Tester {
    -String rol

    +getRol() String
    +setRol(String rol) void
    +getTipoUsuario() String
}

class SistemaUsuario {
    -SistemaUsuario instancia
    -List usuarios

    -SistemaUsuario()

    +getInstancia() SistemaUsuario
    +login(String email, String contraseña) Usuario
    +registrarUsuario(Usuario usuario) void
    +buscarUsuario(String email) Usuario
    +mostrarUsuarios() void
}

class Main {
    +main(String[] args) void
    +mostrarMenu(Usuario usuarioLogueado) void
    +registrarUsuario() void
    +altaTester() void
    +login() Usuario
    +buscarUsuario() void
}

class EmailDuplicadoException {
    +EmailDuplicadoException(String mensaje)
}

class DatosInvalidosException {
    +DatosInvalidosException(String mensaje)
}


Usuario <|-- Administrador
Usuario <|-- Tester

SistemaUsuario "1" --> "*" Usuario : administra

Main --> SistemaUsuario : utiliza

SistemaUsuario ..> EmailDuplicadoException : usa

Main ..> DatosInvalidosException : captura

Main ..> EmailDuplicadoException : captura
```