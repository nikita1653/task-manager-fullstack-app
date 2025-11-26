package com.assignment.backend.dto;
import jakarta.validation.constraints.NotBlank; import jakarta.validation.constraints.Size;
public class TaskRequest { @NotBlank @Size(max=200) private String title; private String description;
  public String getTitle(){return title;} public void setTitle(String t){this.title=t;}
  public String getDescription(){return description;} public void setDescription(String d){this.description=d;}
}
