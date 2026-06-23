package org.car.services;

import org.springframework.stereotype.Service;

@Service
public class HomeService implements ParentService {

    public HomeService() {
        System.out.println(getClass().getName() + " Object Created");
    }

    public void show() {
        System.out.println(ses);
    }
}