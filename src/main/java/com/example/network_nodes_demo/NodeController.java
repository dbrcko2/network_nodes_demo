package com.example.network_nodes_demo;

//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import org.springframework.http.HttpStatus;
//import org.springframework.web.server.ResponseStatusException;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/nodes")
public class NodeController {

   // private final NodeRepository repository = new NodeRepository();
   private final NodeService service;
   public NodeController(NodeService service) {
        this.service = service;
   }

    @GetMapping
//    public List<Node> getAllNodes() {
//        return repository.findAll();
//    }
    public List<Node> getAllNodes() {
        return service.getAllNodes();
    }

    @GetMapping("/{id}")
//    public Node getNodeById(@PathVariable Long id) throws ResponseStatusException {
//        //return repository.findById(id);
//        Node node = repository.findById(id);
//
//        if (node == null) {
//            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Node not found");
//        }
//
//        return node;
//    }
    public Node getNodeById(@PathVariable Long id) {
        return service.getNodeById(id);
    }

    @PostMapping
    public Node addNode(@RequestBody Node node) {
        return service.addNode(node);
    }

    @GetMapping("/vendor/{vendor}")
    public List<Node> getNodesByVendor(@PathVariable String vendor) {
       return service.getNodesByVendor(vendor);
    }

    @GetMapping("/location/{location}")
    public List<Node> getNodesByLocation(@PathVariable String location) {
        return service.getNodesByLocation(location);
    }
}