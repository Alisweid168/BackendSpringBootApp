package com.example.sales_system.CorrectedCode.Part2_SpringBoot;

import java.util.List;

public class HomePermissionProvider {
    public List<String> getDefaultHomePermissions() {
        return List.of("READ_DEVICES", "CONTROL_LIGHTS", "VIEW_CAMERAS");
    }
}
