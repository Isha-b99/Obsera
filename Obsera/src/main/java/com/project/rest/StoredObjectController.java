package com.project.rest;

import com.project.serviceInterface.StoredObjectServiceInterface;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StoredObjectController {

    private final StoredObjectServiceInterface storedObjectService;

    public StoredObjectController(StoredObjectServiceInterface storedObjectService) {
        this.storedObjectService = storedObjectService;
    }
}
