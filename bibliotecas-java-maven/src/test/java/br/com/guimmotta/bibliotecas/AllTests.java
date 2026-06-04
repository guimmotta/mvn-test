package br.com.guimmotta.bibliotecas;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
        TextoServiceTest.class,
        JsonServiceTest.class,
        ColecaoServiceTest.class,
        ClienteServiceTest.class
})
class AllTests {
}
