package com.sysco.ifg.auth.service;

import com.sysco.ifg.auth.model.IntrospectionResult;

public interface IntrospectionService {

    IntrospectionResult introspect(String token);
}

