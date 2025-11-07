package com.bobby.demo.common;

import org.springframework.stereotype.Component;

/*
 * Copyright (c) 2025 Bobby Akyong
 * Author: Bobby Akyong
 *
 * This file is part of demo 3 - Qualifier.
 * Licensed under the MIT License.
 */
@Component
public class TrackCoach implements  Coach {
    @Override
    public String getDailyWorkout() {
        return "Run a hard 5k!";
    }
}
