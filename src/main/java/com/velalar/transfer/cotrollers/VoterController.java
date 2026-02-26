package com.velalar.transfer.cotrollers;

import com.velalar.transfer.models.Voter;
import com.velalar.transfer.services.VoterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/voters")
public class VoterController {
    @Autowired
    private VoterService voterService;

    @PostMapping(value = "/upload", consumes = "multipart/form-data")
    public ResponseEntity<String> uploadExcel(
            @RequestParam("file") MultipartFile file) {

        try {
            return ResponseEntity.ok(voterService.saveExcel(file));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/epic/{epicNumber}")
    public ResponseEntity<Voter> getVoterByEpic(
            @PathVariable String epicNumber) {

        return ResponseEntity.ok(voterService.getByEpic(epicNumber));
    }
}
