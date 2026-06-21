package com.msvc_customers.app.collections;

import com.msvc_customers.app.enums.TypeCustomers;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Document("customers")
public class CustomerCollection {

    @Id
    private String id;
    private TypeCustomers type;
    private String name;
    @Indexed(unique = true)
    private Integer document;
    private LocalDate createAt;

}
