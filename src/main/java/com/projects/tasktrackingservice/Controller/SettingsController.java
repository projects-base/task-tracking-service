package com.projects.tasktrackingservice.Controller;

import com.projects.tasktrackingservice.Enum.Fields;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

import static com.projects.tasktrackingservice.Enum.Fields.*;

@RestController
@RequestMapping("/api/setting")
@CrossOrigin(origins = "http://localhost:4200")
public class SettingsController {

    Map<Fields, Boolean> fieldsMap = new HashMap<>() {{
        put(HEADER, false);
        put(SIDE_BAR, false);
        put(HEADER_ANIMATION, false);
        put(SIDE_BAR_ANIMATION, false);
        put(TASK_ANIMATION, false);
        put(PROJECT_ANIMATION, false);
    }};

    @GetMapping("/field-status/{field}")
    public boolean getFieldStatus(@PathVariable Fields field) {
        return fieldsMap.get(field);
    }

    @PutMapping("/field-status-update/{field}")
    public boolean updateFieldStatus(@PathVariable Fields field) {
        boolean prevValue = fieldsMap.get(field);
        fieldsMap.put(field, !prevValue);
        return fieldsMap.get(field);
    }

    @GetMapping("/field-status")
    public Map<Fields, Boolean> getAllFieldStatus() {
        return fieldsMap;
    }

}
