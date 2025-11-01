package mx.edu.utng.nvg.crudapi.data.remote

import mx.edu.utng.nvg.crudapi.data.model.Estudiante
import mx.edu.utng.nvg.crudapi.data.model.EstudianteRequest
import retrofit2.Response
import retrofit2.http.*


interface ApiService {


    @GET("estudiantes/")
    suspend fun obtenerEstudiantes(
        @Query("skip") skip: Int = 0,
        @Query("limit") limit: Int = 100
    ): Response<List<Estudiante>>

    /**
     * se obtiene un estudiante específico por ID
     * GET http://tu-servidor:8000/estudiantes/{id}
     */
    @GET("estudiantes/{id}")
    suspend fun obtenerEstudiante(
        @Path("id") id: Int
    ): Response<Estudiante>

    /**
     * Crea un nuevo estudiante
     *
     */
    @POST("estudiantes/")
    suspend fun crearEstudiante(
        @Body estudiante: EstudianteRequest
    ): Response<Estudiante>

    /**
     * Actualiza un estudiante existente
     *
     */
    @PUT("estudiantes/{id}")
    suspend fun actualizarEstudiante(
        @Path("id") id: Int,
        @Body estudiante: EstudianteRequest
    ): Response<Estudiante>

    /**
     * Elimina un estudiante
     *
     */
    @DELETE("estudiantes/{id}")
    suspend fun eliminarEstudiante(
        @Path("id") id: Int
    ): Response<Unit>
}
