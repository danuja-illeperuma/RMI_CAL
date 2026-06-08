package com.example.rmi_cal.Service;

import org.springframework.stereotype.Service;

@Service
public class calService {

    public double add(double no1 , double no2){
        return no1 + no2;
    }

    public double sub(double no1 , double no2){
        return no1 - no2;
    }

    public double  mul(double no1 , double no2){
        return no1 * no2;
    }

    public double div(double no1 , double no2){

      return no1 / no2;

    }




}
