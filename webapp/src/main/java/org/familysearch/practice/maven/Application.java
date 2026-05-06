/*
 * © 2026 by Intellectual Reserve, Inc. All rights reserved.
 */

package org.familysearch.practice.maven;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
class Application {

  private Application() {
    // Prevent instantiation
  }
  public static void main(String[] args) {
    SpringApplication.run(Application.class, args);
  }

}
