package com.devank.projects.loveable_clone.entities;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
public class Plan {
    Long id;
 String name;
 String stripePriceId;
 Integer maxProject;
 Integer maxTokensPerDay;
 Integer maxPreviews;
 Boolean unlimitedAi;

 Boolean Active;



}
