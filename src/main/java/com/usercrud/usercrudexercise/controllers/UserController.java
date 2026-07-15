package com.usercrud.usercrudexercise.controllers;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.usercrud.usercrudexercise.models.User;
import com.usercrud.usercrudexercise.models.UserDto;
import com.usercrud.usercrudexercise.repository.UserRepository;

import jakarta.validation.Valid;



@Controller
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserRepository repo;

    // mostrar listado de usuarios
     @GetMapping({"", "/"})
    public String showProductList (Model model) {
        List<User>  users = repo.findAll();
        model.addAttribute("users", users);
        return "users/index";
    }

    // movernos a la pagina de Crear un usuario
    @GetMapping("/create")
    public String showCreatePage(Model model){
        UserDto userDto = new UserDto();
        model.addAttribute("userDto", userDto);
        return "users/CreateUser";
    }

    // guardar los datos con post
    @PostMapping("/create")
    public String crearUser(@Valid @ModelAttribute("userDto") UserDto userDto, BindingResult result) {
        

        if (repo.existsByEmail(userDto.getEmail())) {
            result.rejectValue("email", "error.userDto", "Este correo electrónico ya está registrado por otro usuario.");
        }


        if(result.hasErrors()){
            return "users/CreateUser";
        }

        

        User user = new User();
        user.setName(userDto.getName());
        user.setLastName(userDto.getLastName());
        user.setEmail(userDto.getEmail());
        user.setAge(userDto.getAge());

        repo.save(user);

        return "redirect:/users";

        
    }

    // ir a la pagina de editar
    @GetMapping("/edit")
    public String showEditPage(
        Model model,
        @RequestParam Long id
    ) {

        try {
            User user = repo.findById(id).get();
            model.addAttribute("user", user);

          
            UserDto userDto = new UserDto();
            userDto.setName(user.getName());
            userDto.setLastName(user.getLastName());
            userDto.setEmail(user.getEmail());
            userDto.setAge(user.getAge());
           


            
            model.addAttribute("userDto", userDto);



            
        } catch (Exception ex) {
            System.out.print("Exception: " + ex.getMessage());
        }


        return "users/EditUser";
    }

    // editar post
    @PostMapping("/edit")
    public String updateUser(@RequestParam Long id,
        Model model,
        @Valid @ModelAttribute("userDto") 
        UserDto userDto, 
        BindingResult result) {
        
        try {
            User user = repo.findById(id).get();

            if (repo.existsByEmailAndIdNot(userDto.getEmail(), id)) {
                result.rejectValue("email", "error.userDto", "Este correo electrónico ya está siendo utilizado por otra persona.");
            }

            if(result.hasErrors()){ 
                model.addAttribute("user", user);
                return "users/EditUser";
            }
            user.setName(userDto.getName());
            user.setLastName(userDto.getLastName());
            user.setEmail(userDto.getEmail());
            user.setAge(userDto.getAge());

            repo.save(user);

        } catch (Exception ex) {
            System.out.println("Exception: " + ex.getMessage());
        }

        return "redirect:/users";
           
    }

    // borrrar por id
    @GetMapping("/delete")
    public String deleteProduct(@RequestParam Long id) {
        try {
            User user = repo.findById(id).get();
            repo.delete(user);
            
        } catch (Exception ex) {
            System.out.println("Exception: " + ex.getMessage());
        }

        return "redirect:/users";
    }
    
}   
