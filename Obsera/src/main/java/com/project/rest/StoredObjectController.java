package com.project.rest;

import com.project.serviceInterface.StoredObjectServiceInterface;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/object")
public class StoredObjectController {

    private final StoredObjectServiceInterface storedObjectService;

    public StoredObjectController(StoredObjectServiceInterface storedObjectService) {
        this.storedObjectService = storedObjectService;
    }

//    @PostMapping("/createObject/{bucketId}")
//    public ResponseEntity<>

}
