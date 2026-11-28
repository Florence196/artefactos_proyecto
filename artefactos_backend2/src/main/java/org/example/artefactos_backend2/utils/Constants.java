package org.example.artefactos_backend2.utils;

public class Constants {
    //General endpoints
    public static final String API = "/api";
    public static final String CREATE = "/create";
    public static final String UPDATE = "/update";
    public static final String DELETE = "/delete";
    public static final String GET_ONE = "/get";
    public static final String GET_ALL = "/getAll";

    //Endpoints for RegistroBusqueda
    public static final String REGISTRO_BUSQUEDA = "/registroBusqueda";
    public static final String UPDATE_ENCONTRADO =  "/updateFound";
    public static final String BY_ID_REGISTRO = "/{idRegistro}";
    public static final String BY_TIPO_OBJETO = "/{tipoObjeto}";

    //Entities
    public static final String ENTITY_REGISTRO_Registro =  "Registro";

    //Exceptions Message
    public static final String NOT_FOUND =  " Not Found";
    public static final String JSON_MAPPER = "Cannot map request";

    //Response Message
    public static final String CREATED =  " Created Successfully";
    public static final String UPDATED =  "Updated Successfully";
    public static final String DELETED =  "Deleted Successfully";
    public static final String FOUND  =  "Found";
}
