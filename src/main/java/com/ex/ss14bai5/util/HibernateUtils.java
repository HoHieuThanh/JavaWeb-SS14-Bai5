package com.ex.ss14bai5.util;

import lombok.Getter;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class HibernateUtils {

    @Getter
    private static SessionFactory sessionFactory;

    @Autowired
    public HibernateUtils(SessionFactory factory) {
        sessionFactory = factory;
    }

}

