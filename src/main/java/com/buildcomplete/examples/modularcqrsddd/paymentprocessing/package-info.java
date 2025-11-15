@ApplicationModule(
    displayName = "Payment Processing",
    allowedDependencies = {
        "core::domainsharedkernel",
        "core::domainframework"
    }
)
package com.buildcomplete.examples.modularcqrsddd.paymentprocessing;

import org.springframework.modulith.ApplicationModule;