package com.warehouse.controllers;



import java.io.IOException;
import java.io.InputStream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.warehouse.models.Datawarehouse;
import com.warehouse.service.FileService;
import com.warehouse.service.WarehouseService;

import jakarta.servlet.http.HttpServletResponse;




@RestController
@RequestMapping("/api/v2/datawarehouses")
public class WarehouseController {

	@Value("${project.image}")
	 private String path;

	@Autowired
	private WarehouseService warehouseservice;

	@Autowired
	private FileService fileService;

	@PostMapping("/user/{userID}")
	public ResponseEntity<?>saveDatawarehouse(@PathVariable Long userID,@RequestBody Datawarehouse datawarehouse){
		return new ResponseEntity<>(warehouseservice.saveDatawarehouse(userID,datawarehouse),HttpStatus.CREATED);
	}


	@GetMapping("")
	public ResponseEntity<?> getAllDatawarehouse(){
			return new ResponseEntity<>(warehouseservice.getAllDatawarehouse(),HttpStatus.OK);
	}

	@GetMapping("/{id}")
    public ResponseEntity<Datawarehouse> getwarehouseById(@PathVariable Long id) {
        try {
            Datawarehouse warehouse = warehouseservice.getDatawarehouseById(id);  // This will directly return a User or throw an exception
            return ResponseEntity.ok(warehouse);            // Return the user if found
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();  // Return 404 if user not found
        }
    }


    //user image upload
    @PostMapping("/{warehouseID}/image")
    public ResponseEntity<Datawarehouse> uploadUserImage(@RequestParam("image") MultipartFile image,@PathVariable Long warehouseID) throws IOException, java.io.IOException{

    	Datawarehouse userDto=this.warehouseservice.getDatawarehouseById(warehouseID);


		String FileName;

			 FileName = this.fileService.uploadImage(path, image);



    	userDto.setWhouseFilepath(FileName);
    	Datawarehouse updatewarehouse = this.warehouseservice.editDatawarehouse(userDto,warehouseID);

    	return new ResponseEntity<Datawarehouse>(updatewarehouse,HttpStatus.OK);
    }


    // serve the image
    @GetMapping(value="/image/{imageName}",produces=MediaType.IMAGE_JPEG_VALUE)
    public void downloadImage(@PathVariable("imageName") String imageName,HttpServletResponse response) throws java.io.IOException{
    	InputStream resource= this.fileService.getresource(path, imageName);
    	response.setContentType(MediaType.IMAGE_JPEG_VALUE);
    	StreamUtils.copy(resource, response.getOutputStream());

    }


	@PostMapping("/{id}")
	public ResponseEntity<?> editProduct(@RequestBody Datawarehouse warehouse,@PathVariable Long id){
		return new ResponseEntity<>(warehouseservice.editDatawarehouse(warehouse,id),HttpStatus.OK);

	}
}
