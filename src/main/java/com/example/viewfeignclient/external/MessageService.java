package com.example.viewfeignclient.external;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(
        name = "message-service",                  // logical name
        url = "http://localhost:8082"          // base URL of target service
)
public interface MessageService {

    @GetMapping("/postmsg")
    String postMessage(@RequestParam("msg") String msg);

    @GetMapping("/getmsg/{id}")
    String getMessage(@PathVariable int id);
}
