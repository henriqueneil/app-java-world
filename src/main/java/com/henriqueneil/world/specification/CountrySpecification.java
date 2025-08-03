package com.henriqueneil.world.specification;

import com.henriqueneil.world.entity.CountryEntity;
import com.henriqueneil.world.utils.LongUtils;
import jakarta.persistence.criteria.Predicate;
import org.apache.commons.lang.StringUtils;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.jpa.convert.QueryByExamplePredicateBuilder;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import static java.util.Optional.ofNullable;

public class CountrySpecification {

    private final CountryEntity entity;
    private Map<String, String> parameters;

    private CountrySpecification(CountryEntity entity) {
        this.entity = entity;
        this.parameters = new HashMap<>();
    }

    public static CountrySpecification of(CountryEntity entity) {
        return new CountrySpecification(entity);
    }

    public CountrySpecification parameters(Map<String, String> parameters) {
        this.parameters = parameters;
        return this;
    }

    public Specification<CountryEntity> toSpecification() {
        var from = ofNullable(parameters.get("startDate"))
                .filter(StringUtils::isNotBlank).map(LocalDate::parse).orElse(null);

        var to = ofNullable(parameters.get("endDate"))
                .filter(StringUtils::isNotBlank).map(LocalDate::parse).orElse(null);

        var populationLessThan = LongUtils.of(parameters.get("populationLessThan")).compute();
        var populationGreaterThan = LongUtils.of(parameters.get("populationGreaterThan")).compute();

        var matcher = ExampleMatcher.matching()
                .withMatcher("code", match -> match.exact().ignoreCase())
                .withMatcher("name", match -> match.contains().ignoreCase())
                .withMatcher("capital", match -> match.contains().ignoreCase())
                .withMatcher("currency", match -> match.exact().ignoreCase());

        return (root, query, builder) -> {
            var predicates = new ArrayList<Predicate>();

            if (from != null) {
                predicates.add(builder.greaterThanOrEqualTo(root.get("independenceDay"), from));
            }

            if (to != null) {
                predicates.add(builder.lessThanOrEqualTo(root.get("independenceDay"), to));
            }

            if (populationLessThan != null) {
                predicates.add(builder.lessThanOrEqualTo(root.get("population"), populationLessThan));
            }

            if (populationGreaterThan != null) {
                predicates.add(builder.greaterThanOrEqualTo(root.get("population"), populationGreaterThan));
            }

            var example = Example.of(entity, matcher);
            predicates.add(QueryByExamplePredicateBuilder.getPredicate(root, builder, example));
            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
