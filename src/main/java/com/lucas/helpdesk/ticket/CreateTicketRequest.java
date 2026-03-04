package com.lucas.helpdesk.ticket;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateTicketRequest {

    @NotBlank(message = "title é obrigatório")
    @Size(max = 150, message = "title deve ter no máximo 150 caracteres")
    private String title;

    @NotBlank(message = "description é obrigatório")
    @Size(max = 2000, message = "description deve ter no máximo 2000 caracteres")
    private String description;

    public String getTitle() { return title; }
    public String getDescription() { return description; }

    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
}