package com.warehouse.service;

import java.io.FileNotFoundException;
import java.io.InputStream;

import org.springframework.web.multipart.MultipartFile;

import io.jsonwebtoken.io.IOException;

public interface FileService {

	
	String uploadImage(String path, MultipartFile file) throws IOException, java.io.IOException;
	InputStream getresource(String path, String fileName) throws FileNotFoundException;
}
