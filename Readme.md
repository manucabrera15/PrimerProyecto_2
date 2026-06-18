                   <<abstract>>
                     Usuario
------------------------------------------------
- nombre : String
- email : String
- contraseña : String
- paisDeNacimiento : String
------------------------------------------------
+ getNombre() : String
+ getEmail() : String
+ getContraseña() : String
+ getPaisDeNacimiento() : String
+ getTipoUsuario() : String
------------------------------------------------
            ^                       ^
            |                       |
            |                       |
    Administrador              Tester
--------------------      --------------------
- tipo : String          - rol : String
--------------------      --------------------
+ getTipo()             + getRol()
+ getTipoUsuario()      + getTipoUsuario()


                 SistemaUsuario
------------------------------------------------
- usuarios : List<Usuario>
------------------------------------------------
+ login()
+ registrarUsuario()
+ buscarUsuario()
+ mostrarUsuarios()