package com.ecommerce.amazon.Amazon.Controller;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.ecommerce.amazon.Amazon.DTO.User_DTO;
import com.ecommerce.amazon.Amazon.Entities.User;
import com.ecommerce.amazon.Amazon.Exception.FileEmptyException;
import com.ecommerce.amazon.Amazon.Exception.FileNotExistingException;
import com.ecommerce.amazon.Amazon.Service.User_Service;

@RestController
public class User_Controller {

    @Autowired
    private User_Service service;

    @PostMapping("/add-user")
    public User addUser(@RequestBody User user) {
        return service.addUser(user);
    }

    @GetMapping("/get-all-users")
    public List<User_DTO> getAllUsers() {
        return service.getAllUsers();
    }
    
//    @PostMapping("/upload")
//    public String uploadFile(@RequestPart("file") MultipartFile file) {
//    	
//    	System.out.println(file.getContentType());
//    	System.out.println(file.getOriginalFilename());
//    	System.out.println(file.getSize());
//    	
//    	return file.getOriginalFilename() + " File Uploaded Successfully";
//    	
//    }
    
    @PostMapping("/upload")
    public String uploadMultipleFiles(@RequestPart("files") MultipartFile[] files) throws IOException {
    	

       
        for (MultipartFile file : files) {
            System.out.println("Content Type: " + file.getContentType());
            System.out.println("File Name: " + file.getOriginalFilename());
            System.out.println("File Size: " + file.getSize());
            System.out.println("File Bytes:" + file.getBytes());
            System.out.println("Check The File arre Empty Or Not:"+ file.isEmpty());
//            System.out.println("Upload time:" + file.LocalDateTime.now());
            System.out.println("*************************");
            
//           String path="D:/Upload_File";
//           
//           File file2=new File(path+"/"+file.getOriginalFilename());
//           
//           file2.createNewFile();
//           file.transferTo(file2);
//   return file.getOriginalFilename()+"Uploaded Successfully";
            
            String path = "D:/Upload_File/";
            File folder = new File(path);

            if (!folder.exists()) {
                throw new FileNotExistingException("Upload folder does not exist!");
            }

                if (file.isEmpty()) {
                    throw new FileEmptyException("File is empty: " + file.getOriginalFilename());
                }
 
                    File file2 = new File(path + "/" + file.getOriginalFilename());
                    file.transferTo(file2);
                
         }

        
        return files.length + " Files Uploaded Successfully";
		
    }
}
