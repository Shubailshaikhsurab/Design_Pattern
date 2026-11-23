package com.upgrad.patterns.Service;

import com.upgrad.patterns.Interfaces.IndianDiseaseStat;
import com.upgrad.patterns.Constants.SourceType;
import com.upgrad.patterns.Strategies.DiseaseShStrategy;
import com.upgrad.patterns.Strategies.JohnHopkinsStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class IndiaDiseaseStatFactory {
    private IndianDiseaseStat diseaseShStrategy;
    private IndianDiseaseStat johnHopkinsStrategy;

    @Autowired
    public IndiaDiseaseStatFactory(DiseaseShStrategy diseaseShStrategy, JohnHopkinsStrategy johnHopkinsStrategy)
    {
        this.diseaseShStrategy = diseaseShStrategy;
        this.johnHopkinsStrategy = johnHopkinsStrategy;
    }

    
    //create a method named GetInstance with return type as IndianDiseaseStat and parameter of type sourceType
    public IndianDiseaseStat GetInstance(SourceType sourceType) {
    	//create a conditional statement
    	//if the sourceType is JohnHopkins
    	if (sourceType == SourceType.JohnHopkins) {
    		//return johnHopkinsStrategy
    		return johnHopkinsStrategy;
    	}
    	//if the sourceType is DiseaseSh
    	else if (sourceType == SourceType.DiseaseSh) {
    		//return diseaseShStrategy
    		return diseaseShStrategy;
    	} else {
    		//create a message for invalid disease strategy/sourceType
    		String message = String.format("Invalid disease strategy/sourceType: %s", sourceType);
    		//throw the message as an Illegal argument exception
    		throw new IllegalArgumentException(message);
    	}
    }
    
    
}
