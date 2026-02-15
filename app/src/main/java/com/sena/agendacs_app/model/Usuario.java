package com.sena.agendacs_app.model;


    public class Usuario {
        private int id;
        private String nombre;
        private String rol;

        public Usuario(int id, String nombre, String rol) {
            this.id = id;
            this.nombre = nombre;
            this.rol = rol;
        }

        // Getters
        public String getNombre() { return nombre; }
        public String getRol() { return rol; }
}
