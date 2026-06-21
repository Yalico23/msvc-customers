package com.msvc_customers.app.collections;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "customers_business")
public class CustomerBusinessCollection {

    @Id
    private String id;
    private String customer_id;
    private String company_name;
    private Long ruc;
}
