/**
 * @author mohnishkumar on 02 Feb, 2026 at 23:14:18
 */

package com.projectJob.Linkedin.connection_service.entity;

import lombok.Data;
import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;

@Node
@Data
public class Person {
    @Id
    @GeneratedValue
    private Long id;

    private Long userId; //we are going to use this

    private String name;

}
