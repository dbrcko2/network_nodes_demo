package com.example.network_nodes_demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;


import java.util.List;

@RestController
@RequestMapping("/nodes")
public class NodeController {

    private final NodeRepository repository = new NodeRepository();

    @GetMapping
    public List<Node> getAllNodes() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Node getNodeById(@PathVariable Long id) throws ResponseStatusException {
        //return repository.findById(id);
        Node node = repository.findById(id);

        if (node == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Node not found");
        }

        return node;
    }

}