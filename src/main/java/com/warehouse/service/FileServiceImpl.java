package com.warehouse.service;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import io.jsonwebtoken.io.IOException;
import jakarta.persistence.criteria.Path;

@Service
public class FileServiceImpl implements FileService {

	@Override
	public String uploadImage(String path, MultipartFile file)  throws IOException  {
		//file name
				String name=file.getOriginalFilename();
				
				//full path
				String filePath=path+File.separator+name;
				
				//create folder if not exist
				
				File f=new File(path);
				if(!f.exists()) {
					f.mkdirs();
				}
				
				try {
					Files.copy(file.getInputStream(),Paths.get(filePath));
				} catch (java.io.IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				return name ;

	}

	@Override
	public InputStream getresource(String path, String fileName) throws FileNotFoundException {

String fullPath= path + File.separator +fileName;
InputStream is= new FileInputStream(fullPath);
		return is;
	}

	}
