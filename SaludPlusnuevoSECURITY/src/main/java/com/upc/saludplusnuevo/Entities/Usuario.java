package com.upc.saludplusnuevo.Entities;

import jakarta.persistence.*;

import java.util.List;
import java.util.Set;

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idUsuario; // Mapea id_usuario

    @Column(name = "nombre", length = 100, nullable = false)
    private String nombre;

    @Column(name = "dni", length = 8, unique = true)
    private String dni;

    @Column(name = "correo", length = 100, unique = true, nullable = false)
    private String correo;

    @Column(name = "telefono", length = 9)
    private String telefono;

    @Column(name = "direccion", length = 200)
    private String direccion;

    @Column(name = "comunidad", length = 30)
    private String comunidad;

    @Column(name = "username", length = 20, unique = true, nullable = false)
    private String username;

    @Column(name = "password", length = 200, nullable = false)
    private String password;

    private Boolean enabled;

    // --- Relaciones ---
    @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinTable(
            name = "usuarios_roles",
            joinColumns = @JoinColumn(name = "id_usuario"),
            inverseJoinColumns = @JoinColumn(name = "id_rol")
    )
    private List<Role> roles;

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL)
    private Set<CitaMedica> citasMedicas;

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL)
    private Set<HistoriaClinica> historiasClinicas;

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL)
    private Set<Notificacion> notificaciones;

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL)
    private Set<Geolocalizacion> geolocalizaciones;

    public Usuario() {
    }

    public Usuario(int idUsuario, String nombre, String dni, String correo, String telefono, String direccion, String comunidad, String username, String password, Boolean enabled, List<Role> roles, Set<CitaMedica> citasMedicas, Set<HistoriaClinica> historiasClinicas, Set<Notificacion> notificaciones, Set<Geolocalizacion> geolocalizaciones) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.dni = dni;
        this.correo = correo;
        this.telefono = telefono;
        this.direccion = direccion;
        this.comunidad = comunidad;
        this.username = username;
        this.password = password;
        this.enabled = enabled;
        this.roles = roles;
        this.citasMedicas = citasMedicas;
        this.historiasClinicas = historiasClinicas;
        this.notificaciones = notificaciones;
        this.geolocalizaciones = geolocalizaciones;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getComunidad() {
        return comunidad;
    }

    public void setComunidad(String comunidad) {
        this.comunidad = comunidad;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public List<Role> getRoles() {
        return roles;
    }

    public void setRoles(List<Role> roles) {
        this.roles = roles;
    }

    public Set<CitaMedica> getCitasMedicas() {
        return citasMedicas;
    }

    public void setCitasMedicas(Set<CitaMedica> citasMedicas) {
        this.citasMedicas = citasMedicas;
    }

    public Set<HistoriaClinica> getHistoriasClinicas() {
        return historiasClinicas;
    }

    public void setHistoriasClinicas(Set<HistoriaClinica> historiasClinicas) {
        this.historiasClinicas = historiasClinicas;
    }

    public Set<Notificacion> getNotificaciones() {
        return notificaciones;
    }

    public void setNotificaciones(Set<Notificacion> notificaciones) {
        this.notificaciones = notificaciones;
    }

    public Set<Geolocalizacion> getGeolocalizaciones() {
        return geolocalizaciones;
    }

    public void setGeolocalizaciones(Set<Geolocalizacion> geolocalizaciones) {
        this.geolocalizaciones = geolocalizaciones;
    }
}