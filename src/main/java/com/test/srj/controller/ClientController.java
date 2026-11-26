package com.test.srj.controller;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.test.srj.model.dtos.ClientDto;
import com.test.srj.model.dtos.ServiceResponse;
import com.test.srj.service.IClientService;

@RestController
@CrossOrigin(origins = { "http://localhost:8080" })
@RequestMapping("/api")
public class ClientController {
	@Autowired
	private IClientService clientService;
	
	@CrossOrigin(origins = "http://localhost:4200")
    @GetMapping("/clients")
    public ResponseEntity<List<ClientDto>> getClients() {
    	return ResponseEntity.ok(clientService.findAll());
    	
    }

	@CrossOrigin(origins = "http://localhost:4200")
    @PostMapping("/client")
    public ResponseEntity<ServiceResponse> saveClient(@RequestBody ClientDto client) {
    	ServiceResponse serviceReponse = new ServiceResponse();
    	int result = clientService.save(client);
    	if (result == 1) {
    		serviceReponse.setSuccess(true);
	    	serviceReponse.setMessage("Client saved with sucesss");
    	}
    	
    	return new ResponseEntity<>(serviceReponse, HttpStatus.OK);
    	
    }

	@Operation(
			summary = "Eliminar un cliente por ID",
			description = "Elimina el registro correspondiente al ID indicado en SQL Server."
	)
	@ApiResponses({
			@ApiResponse(
					responseCode = "204",
					description = "Registro eliminado exitosamente",
					content = @Content(mediaType = "application/json")
			),
			@ApiResponse(
					responseCode = "404",
					description = "Cliente no encontrado con el ID proporcionado",
					content = @Content(mediaType = "application/json", schema = @Schema(implementation = ServiceResponse.class),
					examples = @ExampleObject(name = "cliente no encontrado", summary = "Id no existe", value = """
                            {
                            				"code": "false",
                            				"message": "Data not found with this id: 1"
                            }"""))
			),
			@ApiResponse(
					responseCode = "503",
					description = "Error de conexión o transacción con SQL Server",
					content = @Content(mediaType = "application/json", schema = @Schema(implementation = ServiceResponse.class),
							examples = @ExampleObject(name = "Error en base de datos", summary = "Error en base de datos", value = """
                                    {
                                    				"code": "false",
                                    				"message": "Database exception"
                                    }"""))
			)
	})
	@CrossOrigin(origins = "http://localhost:4200")
	@DeleteMapping("/client/{id}")
	public ResponseEntity<ServiceResponse> deleteClient(@PathVariable Integer id) {
		ServiceResponse serviceReponse = new ServiceResponse();
		int result = clientService.delete(id);
		if (result == 1) {
			serviceReponse.setSuccess(true);
			serviceReponse.setMessage("Client delete with sucesss");
			return new ResponseEntity<>(serviceReponse, HttpStatus.NO_CONTENT);
		}

		serviceReponse.setSuccess(false);
		serviceReponse.setMessage("Data not found with this id: " + id);

		return new ResponseEntity<>(serviceReponse, HttpStatus.NOT_FOUND);

	}
	
}
