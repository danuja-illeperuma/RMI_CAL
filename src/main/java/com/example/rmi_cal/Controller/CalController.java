package com.example.rmi_cal.Controller;

import com.example.rmi_cal.Service.calService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Calculation")
public class CalController {

    @Autowired
    calService calService;

    @GetMapping("/add")
     double add(@RequestParam double number1, @RequestParam double number2){
       return calService.add(number1,number2);
    }

    @GetMapping("/subtract")
    double substract(@RequestParam double number1, @RequestParam double number2){
        return calService.sub(number1,number2);
    }

    @GetMapping("/multiply")
    double multiply(@RequestParam double number1, @RequestParam double number2){
        return calService.mul(number1,number2);
    }

    @GetMapping("/divide")
    double divide(@RequestParam double number1, @RequestParam double number2){
        if(number2==0){
            throw new ArithmeticException("can't divide by zero");
        }
        return calService.div(number1,number2);
    }



}
