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
              ^                         ^
              |                         |
              |                         |
      Administrador                 Tester
-------------------------     -------------------------
- tipo : String              - rol : String
-------------------------     -------------------------
+ getTipo() : String         + getRol() : String
+ getTipoUsuario()           + getTipoUsuario()


                    SistemaUsuario
------------------------------------------------
- instancia : SistemaUsuario
- usuarios : List<Usuario>
------------------------------------------------
- SistemaUsuario()
+ getInstancia() : SistemaUsuario
+ login(email, contraseña) : Usuario
+ registrarUsuario(usuario) : boolean
+ buscarUsuario(email) : Usuario
+ mostrarUsuarios() : void
------------------------------------------------
                 |
                 |
                 | administra
                 |
                 *
              Usuario


                 Main
------------------------------------------------
+ main(args : String[]) : void
+ mostrarMenu(usuarioLogueado : Usuario) : void
+ registrarUsuario() : void
+ login() : Usuario
+ buscarUsuario() : void
------------------------------------------------
                 |
                 |
                 | utiliza
                 |
                 v
          SistemaUsuario



          EmailDuplicadoException
------------------------------------------------
<<Exception>>
------------------------------------------------
+ EmailDuplicadoException(mensaje : String)
------------------------------------------------


          DatosInvalidosException
------------------------------------------------
<<Exception>>
------------------------------------------------
+ DatosInvalidosException(mensaje : String)
------------------------------------------------