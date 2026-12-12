package com.accidentdetection.lora;

import org.springframework.stereotype.Service;

@Service
public class LoRaService {

    public String sendMessage(LoRaMessage message) {

        return "LoRa message sent successfully for accident "
                + message.getAccidentId()
                + " to Police and Hospital";
    }

    public String receiveMessage(LoRaMessage message) {

        return "LoRa message received for accident "
                + message.getAccidentId();
    }
}