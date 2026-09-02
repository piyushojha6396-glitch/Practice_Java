package com.cfs.demo.exception;

public class ResourcesNotFoundException extends RuntimeException{

    public ResourcesNotFoundException(String msg){
        super(msg);
    }
}
