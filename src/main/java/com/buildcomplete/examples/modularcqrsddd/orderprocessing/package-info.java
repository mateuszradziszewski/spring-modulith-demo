@ApplicationModule(
    displayName = "Order Processing",
    allowedDependencies = {
        "paymentprocessing::events",
        "core::domainsharedkernel",
        "core::domainframework"
    }
)
package com.buildcomplete.examples.modularcqrsddd.orderprocessing;

import org.springframework.modulith.ApplicationModule;