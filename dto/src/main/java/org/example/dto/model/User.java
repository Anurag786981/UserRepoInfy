package org.example.dto.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import org.example.dto.Annotation.MyAnnotation;

@Data
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
   private  int id;

    @Column(name= "Name",length = 20)
    //For Validation we have to add dep. springboot-statrter-validation
    @NotBlank(message = "Name cannot be Empty")
    @Size(min=2, max=20, message="Name must be 2-20 characters")
    private String name;

    @Column(name="City",length = 10)
    @NotBlank(message = "City cannot be balnk ")
    private String city;


    @Min(value =1 ,message = "Age is not Less than 1")
    @Max(value = 100, message = "Age is not greater than 100")
    @Column(name= "Age")
    private int age;

    @Email(message= "please enter a valid email")
    @NotBlank(message = "Email is required")
    private String email;

    @MyAnnotation(message="invalid UserType")
    private String userType;


}
