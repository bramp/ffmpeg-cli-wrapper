JDK_VERSIONS := 11 17 21
MVN ?= mvn

.PHONY: all install format format-check analyze test test-all test-ci fix upgrade clean help version compile check-format check-style examples check-examples

all: format-check analyze test

help:
	@echo "Usage:"
	@echo "  make all            - Run format-check, analyze, and test"
	@echo "  make install        - Download Maven dependencies offline"
	@echo "  make format         - Auto-format code (Google Java Style)"
	@echo "  make format-check   - Check code formatting (Google Java Style)"
	@echo "  make analyze        - Run checkstyle and test-compile"
	@echo "  make test           - Run tests with current JDK"
	@echo "  make test-all       - Run full verify on all supported JDKs ($(JDK_VERSIONS))"
	@echo "  make test-ci        - Run exact CI verification suite"
	@echo "  make fix            - Apply auto-formatting"
	@echo "  make upgrade        - Check for dependency and plugin updates"
	@echo "  make compile        - Run clean compile on all supported JDKs ($(JDK_VERSIONS))"
	@echo "  make examples       - Regenerate EXAMPLES.md and README.md from test source code"
	@echo "  make check-examples - Verify EXAMPLES.md and README.md are up to date"
	@echo "  make version        - Show current project version"
	@echo "  make test-jdk-XX    - Run tests on a specific JDK version (e.g., make test-jdk-11)"

install:
	$(MVN) --batch-mode --no-transfer-progress dependency:go-offline -Dgpg.skip

version:
	@$(MVN) help:evaluate -Dexpression=project.version -q -DforceStdout
	@echo

format:
	$(MVN) fmt:format

format-check:
	$(MVN) fmt:check

check-format: format-check

analyze:
	$(MVN) checkstyle:check test-compile -Dgpg.skip

check-style:
	$(MVN) checkstyle:check

test:
	$(MVN) test -Dgpg.skip

test-all: $(addprefix test-jdk-,$(JDK_VERSIONS))

test-ci:
	$(MVN) --batch-mode --no-transfer-progress fmt:check checkstyle:check verify -Dgpg.skip

fix: format

upgrade:
	$(MVN) versions:display-dependency-updates versions:display-plugin-updates

clean:
	$(MVN) clean

compile: $(addprefix compile-jdk-,$(JDK_VERSIONS))

test-jdk-%:
	@echo "------------------------------------------------------------"
	@echo "Testing with JDK $*..."
	@actual_home=$$(/usr/libexec/java_home -v $* 2>/dev/null); \
	actual_version=$$([ -n "$$actual_home" ] && "$$actual_home/bin/java" -XshowSettings:properties -version 2>&1 | grep "java.specification.version" | awk '{print $$3}' | tr -d '"'); \
	if [ "$$actual_version" != "$*" ]; then \
		brew_path=$$(brew --prefix openjdk@$* 2>/dev/null); \
		if [ -n "$$brew_path" ] && [ -d "$$brew_path/libexec/openjdk.jdk/Contents/Home" ]; then \
			actual_home="$$brew_path/libexec/openjdk.jdk/Contents/Home"; \
			actual_version=$$("$$actual_home/bin/java" -XshowSettings:properties -version 2>&1 | grep "java.specification.version" | awk '{print $$3}' | tr -d '"'); \
		fi; \
	fi; \
	if [ "$$actual_version" != "$*" ]; then \
		echo "ERROR: JDK $* not found or not active."; \
		echo "To install it, run: brew install openjdk@$*"; \
		exit 1; \
	fi; \
	export JAVA_HOME="$$actual_home"; \
	$(MVN) -version; \
	$(MVN) clean verify -Dgpg.skip

compile-jdk-%:
	@echo "------------------------------------------------------------"
	@echo "Compiling with JDK $*..."
	@actual_home=$$(/usr/libexec/java_home -v $* 2>/dev/null); \
	actual_version=$$([ -n "$$actual_home" ] && "$$actual_home/bin/java" -XshowSettings:properties -version 2>&1 | grep "java.specification.version" | awk '{print $$3}' | tr -d '"'); \
	if [ "$$actual_version" != "$*" ]; then \
		brew_path=$$(brew --prefix openjdk@$* 2>/dev/null); \
		if [ -n "$$brew_path" ] && [ -d "$$brew_path/libexec/openjdk.jdk/Contents/Home" ]; then \
			actual_home="$$brew_path/libexec/openjdk.jdk/Contents/Home"; \
			actual_version=$$("$$actual_home/bin/java" -XshowSettings:properties -version 2>&1 | grep "java.specification.version" | awk '{print $$3}' | tr -d '"'); \
		fi; \
	fi; \
	if [ "$$actual_version" != "$*" ]; then \
		echo "ERROR: JDK $* not found or not active."; \
		echo "To install it, run: brew install openjdk@$*"; \
		exit 1; \
	fi; \
	export JAVA_HOME="$$actual_home"; \
	$(MVN) -version; \
	$(MVN) clean compile

examples:
	python3 tools/generate_examples.py

check-examples:
	@python3 tools/generate_examples.py
	@if ! git diff --quiet EXAMPLES.md README.md; then \
		echo "ERROR: EXAMPLES.md or README.md is out of date. Run 'make examples' and commit the result."; \
		git diff EXAMPLES.md README.md; \
		exit 1; \
	fi
	@echo "EXAMPLES.md and README.md are up to date."
