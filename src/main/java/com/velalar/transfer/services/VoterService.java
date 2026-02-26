package com.velalar.transfer.services;


import com.velalar.transfer.models.Voter;
import com.velalar.transfer.repositories.VoterRepository;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;



@Service
public class VoterService {

    @Autowired
    private VoterRepository voterRepository;

    public String saveExcel(MultipartFile file) throws Exception {

        Workbook workbook = new XSSFWorkbook(file.getInputStream());
        Sheet sheet = workbook.getSheetAt(0);

        DataFormatter formatter = new DataFormatter();

        for (Row row : sheet) {

            if (row.getRowNum() < 3) continue;
            if (row.getCell(0) == null) continue;

            String firstColumn = formatter.formatCellValue(row.getCell(0)).trim();

            // Skip empty rows
            if (firstColumn.isEmpty()) continue;

            // Skip "பிரிவு" rows
            if (firstColumn.startsWith("பிரிவு")) continue;

            // Skip if first column is not number
            if (!firstColumn.matches("\\d+")) continue;

            String name = formatter.formatCellValue(row.getCell(1)).trim();

            // ✅ Skip long unwanted text rows
            if (name.length() > 50) continue;

            String epic = formatter.formatCellValue(row.getCell(6)).trim();

            // Skip invalid EPIC
            if (epic.length() > 20 || epic.isEmpty()) continue;

            Voter voter = new Voter();

            voter.setSerialNumber(Integer.parseInt(firstColumn));
            voter.setName(name);
            voter.setRelationName(formatter.formatCellValue(row.getCell(2)));
            voter.setHouseNumber(formatter.formatCellValue(row.getCell(3)));
            voter.setAge(Integer.parseInt(formatter.formatCellValue(row.getCell(4))));
            voter.setGender(formatter.formatCellValue(row.getCell(5)));
            voter.setEpicNumber(epic);

            voterRepository.save(voter);
        }




        workbook.close();
        return "Voter Data Saved Successfully";
    }

    public Voter getByEpic(String epicNumber) {
        return voterRepository.findById(epicNumber)
                .orElseThrow(() -> new RuntimeException("Voter not found"));
    }
}
