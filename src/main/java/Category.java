/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lucas
 */
public enum Category {
    FESTA,
    SHOW,
    ESPORTE,
    CULTURA,
    OUTRO;
    
    public static Category fromString(String s) {
        try {
            return Category.valueOf(s.trim().toUpperCase());
        } catch (Exception e) {
            return OUTRO;
        }
    }
    
    public static String listALL() {
        StringBuilder sb = new StringBuilder();
        for (Category c : Category.values()) {
            if (sb.length() > 0) sb.append(",");
            sb.append(c.name());
        }
        return sb.toString();
    }
    
}
