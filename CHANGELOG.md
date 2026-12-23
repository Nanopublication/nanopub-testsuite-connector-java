## [1.1.0](https://github.com/Nanopublication/nanopub-testsuite-connector-java/compare/1.0.0...1.1.0) (2026-12-23)

### Features

* read the template and query cases of the testsuite ([58b9ace](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/58b9ace90a97928409473f9f1c216f29ad9023fe))

### Dependency updates

* **core-deps:** add SLF4J and RDF4J dependencies ([4353369](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/435336911cfcefaaf4f4344d91c210ef0a87b052))
* **core-deps:** define rdf4j dependency through BOM import ([91089ae](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/91089ae849a4eb3c1501c8e178f271e31c0e5944))
* **core-deps:** update commons.io.version to v2.22.0 ([14073f6](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/14073f6147f3873c5d6b5564fd7155f6c0012e82))
* **core-deps:** update dependency org.apache.commons:commons-lang3 to v3.21.0 ([1faf9f8](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/1faf9f8f99200090bf0c12d05ba028f1e57a806b))
* **core-deps:** update dependency org.apache.commons:commons-lang3 to v3.22.0 ([610b723](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/610b7239f2fe3ab77464a0dcfd6fa11b7895a965))
* **core-deps:** update dependency org.junit:junit-bom to v6.1.1 ([bd94ed4](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/bd94ed43c377acb16c438024da951a1d40755f0b))
* **core-deps:** update net.trustyuri:trustyuri dependency to v1.24.0 ([e3cbd1e](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/e3cbd1e3e0584f38b07eeebd0690866ee521106d))
* **core-deps:** update rdf4j.version to v5.3.1 ([d0e26ac](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/d0e26ac6d1433b620f88630502cfaa2c3b1f9883))
* **core-deps:** update rdf4j.version to v5.3.2 ([9b13ae8](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/9b13ae810aee162b7dbfa175af608c3e44c9e958))
* **core-deps:** update slf4j monorepo to v2.0.18 ([91db80f](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/91db80feef450f2d20824c3c8a566a3ae8679791))
* **core-deps:** update trustyuri.version to v1.24.1 ([aa7fa4a](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/aa7fa4a0bb6161fc90daf4da2d51075a9e2d5feb))
* **deps:** update dependency maven to v3.10.0 ([8237e88](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/8237e8832b8c9816b7a5bbc6812d0cd29eacb181))
* **deps:** update dependency maven to v3.10.1 ([9007150](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/9007150b407be80780ca4d147a86a98947a45a07))
* **deps:** update dependency maven to v3.10.2 ([df342c5](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/df342c5b4a554640d576cce1094924f08513a117))
* **deps:** update dependency maven to v3.10.3 ([aa0216b](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/aa0216b56851e856c777189b31507df7c44737f3))
* **deps:** update dependency maven to v3.9.16 ([911ddc7](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/911ddc755f45ae88d0c94af894dfbfa7c31474a8))
* **deps:** update dependency semantic-release to v26 ([3609efd](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/3609efd9839aa680948d9dd8156790e6a2e9e907))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.158 ([cf2fb11](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/cf2fb11842986021efd4cae43fbaf84885237dcf))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.159 ([fec0802](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/fec0802e65fc00afe898ad04cd06e94b4b590478))
* **deps:** update slf4j monorepo to v2.0.19 ([66c1a90](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/66c1a90a8f08482e8c9952d5714e69e7bd24ad9a))
* **deps:** update slf4j monorepo to v2.0.20 ([1fbdbbb](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/1fbdbbbdecef190215505ff0ffe4c725db02bc60))
* **deps:** update the lockfile for semantic-release 26 ([50e27ea](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/50e27eae4465d8c5b658790260e129e2f7ab778e)), references [npm/cli#9347](https://github.com/npm/cli/issues/9347)

### Bug Fixes

* `extractNanopubUri` method looks for the triple defining the NP and not for the prefix "this:" ([dba07ca](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/dba07cad7858b4c18489caa63828d22704b7c7ff))
* delete extracted testsuite on exit and download it once per test run ([5b366c1](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/5b366c1524cb594837aabc1ef1f9a3d8f3f2d524))
* **indexing:** don't fail on a file with no readable nanopub URI ([fa99b2b](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/fa99b2bde9dc14c7a3b8fb2b17dd48894a5e7f72))

### Documentation

* fix README examples to match the actual API ([c28f797](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/c28f797c5554a4745f2b8931c3c026ce28f84271))

### Tests

* cover every branch of the connector ([459af61](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/459af61ddbf7db579394f8bbb641373ce4c9a16f))
* **deps:** add JUnit bom dependency ([a1f47ad](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/a1f47ad01c9288d236ff31d8ab10f3b587cb4e62))
* **deps:** update dependency org.junit:junit-bom to v6.1.2 ([a9b8897](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/a9b88972d9aef07fc792539376e47c79411f56d6))
* **deps:** update dependency org.junit:junit-bom to v6.1.3 ([cdd6b7c](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/cdd6b7c76bcfbf212007be62e688c3dddc876cc1))
* **deps:** update junit-framework monorepo to v5.14.4 ([270e831](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/270e831e19421d6774ee23b68521d0aed0e2a087))
* **deps:** update junit-framework monorepo to v6 ([91b786e](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/91b786ee331a966c2c0542592e6b308546004b0f))

### Build and continuous integration

* add JaCoCo Maven plugin for code coverage reporting ([66712bc](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/66712bcb8a2f6f3e3bbf9f70a83f32503ddc29ac))
* **deps:** lock file maintenance ([588e634](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/588e634b651f2637cfd17de3b100dfc092b7f67a))
* **deps:** update actions/checkout action to v6 ([9b2ebba](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/9b2ebbac24b2ded5cf9be87ff5cc7bbdde1dae76))
* **deps:** update actions/checkout action to v6.0.3 ([1237ccd](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/1237ccd2a33f14dd6a7257b7d7cf9b1c4a69df22))
* **deps:** update actions/checkout action to v7 ([2a1b427](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/2a1b42779a939f8ec2f4846b3a30df8faa100925))
* **deps:** update actions/checkout action to v7.0.1 ([829f2ba](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/829f2bad6c83c8ce220ed88910fdf29089c7b840))
* **deps:** update actions/setup-java action to v5.2.0 ([814c7ef](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/814c7ef1896cc66e0615352de10941341be7dd18))
* **deps:** update actions/setup-java action to v5.3.0 ([774fde0](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/774fde0ba52d7d0a1fd6f2627cdb4b1450d0f4bd))
* **deps:** update actions/setup-java action to v5.4.0 ([29da0e3](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/29da0e351fb1a14c2ab48e1bbbbaf4eef5f3e60f))
* **deps:** update actions/setup-java action to v5.5.0 ([1f0fa19](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/1f0fa198d4a141c94d12d798c905e656a77ac8cb))
* **deps:** update actions/setup-java action to v5.6.0 ([b736919](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/b7369190931e48f3312ff67ee0278326830bad1e))
* **deps:** update actions/setup-java action to v5.7.0 ([7b2f5ee](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/7b2f5ee695d8137e74a498620bb45da9688991a0))
* **deps:** update actions/setup-java action to v6 ([a95e2be](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/a95e2be23c7b8cd9217b90cac160c7a0fffdbacf))
* **deps:** update actions/setup-java action to v6.0.1 ([b8b7c0a](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/b8b7c0ac78d2e0eb92b9c900f35eec286a29edff))
* **deps:** update actions/setup-java action to v6.1.0 ([0c23af1](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/0c23af137bd1b3cee8c75418386c804e1f281e8b))
* **deps:** update actions/setup-java action to v6.2.0 ([97ea18e](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/97ea18ec5c428e378b01c9fc490a72beb69d01cc))
* **deps:** update actions/setup-java action to v6.3.0 ([a721670](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/a721670d97ef952454fe761846d6ff440058c741))
* **deps:** update actions/setup-node action to v6 ([248b2ab](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/248b2ab7eef089e8e47ad24db6a85d5d73bcb66d))
* **deps:** update actions/setup-node action to v7 ([1d7f6ef](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/1d7f6ef3824f5cb66f5c8cfb0167f46b6a78e25a))
* **deps:** update actions/setup-node action to v7.1.0 ([034db55](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/034db55fdf34b59f66026c5f1f3ef96451d19343))
* **deps:** update actions/setup-node action to v7.2.0 ([f1180c1](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/f1180c173aa44f3eaca25fa4c8b4be7ad0c1ec22))
* **deps:** update central.publishing.plugin.version to v0.11.0 ([c7269e7](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/c7269e7cbfd5d3c92e57119669cdf90c72f76aa4))
* **deps:** update coverallsapp/github-action action to v2.3.8 ([c604dd2](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/c604dd28c6f3955657538bdf98c65919a6a8492b))
* **deps:** update dependency node to v24.22.3 ([4315c8b](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/4315c8bb8f9bc6bf6ff1954d7c045bac28efbad9))
* **deps:** update dependency node to v24.23.0 ([6f4228c](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/6f4228c024b1bca1cdd4f3327872a03824cc0502))
* **deps:** update dependency node to v24.24.0 ([2a34a2c](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/2a34a2cccfcc37af65a1dffa2deccabcd4a5fd0c))
* **deps:** update dependency node to v26 ([9d98650](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/9d986501bfa7ba88b2905e331208ae15f0c234ea))
* **deps:** update dependency org.jacoco:jacoco-maven-plugin to v0.8.16 ([88e5c5a](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/88e5c5a0e71b013eda458fc4405edbab64aa6858))
* **deps:** update dependency org.sonatype.central:central-publishing-maven-plugin to v0.12.0 ([e9ac082](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/e9ac0828ed7630bfca5a252e0e3d0b94fe88baae))
* **deps:** update jacoco.version to v0.8.15 ([b69eacc](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/b69eaccaea4adc7875d60a7850f595f01e5ac3bc))
* **deps:** update maven.gpg.plugin.version to v3.2.8 ([c109e2d](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/c109e2d33a9a6ed49d43b24c78813c8640f46b7e))
* **deps:** update maven.javadoc.plugin.version to v3.12.0 ([d268fae](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/d268fae7fc9c88e8fad70ff90d3689b28fee0b70))
* **deps:** update maven.release.plugin.version to v3.3.1 ([b052a58](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/b052a58a985080df356ea107901db79a35cfb803))
* **deps:** update maven.source.plugin.version to v3.4.0 ([3db250d](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/3db250d6e70f5858bb9ab52f87ae5b7aaf4f58f5))
* **deps:** update Node.js to v24.11.1 ([cf69e18](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/cf69e18cbe1db7c3c191254db1387d61fa788035))
* **test:** add Coveralls integration for code coverage reporting ([4f42fa6](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/4f42fa626a7c33a07ec15b03e22fad9ca7280eae))

### General maintenance

* add Renovate configuration file for dependency management ([3e07631](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/3e07631e04b83a69784ca7602708a1c387d2a771))
* **config:** migrate config renovate.json ([166d324](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/166d3246d0ff8a06125175986a41e9b0b7faca89))
* log entry indexing at debug with parameterized message ([4c351fd](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/4c351fd847e4472d344e446a96731fba35718f0b))
* move plugin versions in properties section for better dependency management ([8314ddd](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/8314ddda2e97cd46dadfb70f31a81f3ae65626a7))
* **readme:** add badges ([c5bd552](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/c5bd5527d0c5458de546eec6f68f20215867b0bc))
* **renovate:** add package rules for dependency update triggers ([73434d2](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/73434d227e613e44f040a8a91fea0d4d769eff03))
* **renovate:** add semantic commit rule for test dependencies ([4dd6bb4](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/4dd6bb4eb8ef36fc030d61657034edc3023e219d))
* **renovate:** derive semantic commit scope from the resolved type ([2d2de71](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/2d2de719d6345454b33d14bb65d05c146bae81c7))
* **renovate:** tag JUnit updates as test(deps) ([5a090e7](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/5a090e7950ffd3c975979c6fcbdca8ebc22462c9))
* resolve RDF format explicitly from the file extension ([27e5f29](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/27e5f29140fe3ea3dcd4dc25d8acabc65570fbe3))
* setting next snapshot version [skip ci] ([315daea](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/315daea8e973bf8fc5ac7151ecafa0bd30c177ff))

### Refactoring

* **indexing:** drop two unreachable branches in extractNanopubUri ([6fefcf6](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/6fefcf648aa91d3fbb5b87e9ed0d36685a55c399))

## 1.0.0 (2026-03-17)

### Features

* **NanopubTestSuite:** add method to retrieve transform profile from testsuite ([f74fc40](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/f74fc40a9e96b625a34ad59c74184feb2db3d0fc))
* **NanopubTestSuite:** update data structures to store multiple entries by artifact code and nanopub URI ([3d26eaf](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/3d26eaffee2fff55e2d08848185c46da9e1d76bc))

### Dependency updates

* **deps:** update dependency maven to v3.9.14 ([a7757bd](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/a7757bdf4f6e14469fe6726775fcb667cb55ffce))
* **deps:** update dependency maven to v3.9.14 ([abf307e](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/abf307ecf07dccab78366764c961d33a72c06e63))

### Documentation

* add Javadoc annotations to classes and methods in the test suite ([c1e630e](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/c1e630e9262cb7b9989f3e592ed750ae886b8efa))
* add package-info.java for nanopublication test suite documentation ([ba26ca7](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/ba26ca78a45d17bf8a200fcb689d88d8aba0edde))

### Revert previous changes

* downgrade version to 1.0.0-SNAPSHOT in pom.xml since package wasn't published to Maven Central ([742bc57](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/742bc57df1e4cc54888112cd9e0ffe77a241605a))
* remove CHANGELOG ([97b7b25](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/97b7b2526a847955e234e8576fcd7fd2aad385e1))
* remove CHANGELOG (again) ([e82776c](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/e82776c3443dec2f842f35cbb8b3e828f94d512b))

### Build and continuous integration

* add CI activation property to release profile ([363f31d](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/363f31d0be628ded5d54c1a0355b13369060c330))
* add GitHub Actions workflow for autorelease ([126f611](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/126f6119d6964c7ed8896e9de4fad8778fc7e94b))
* add Maven release profile and settings for OSSRH deployment ([2d18673](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/2d186736cf155bba23024b1e7e063b6b1c6ae0f8))
* add maven test workflow ([9550bdc](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/9550bdc37a2e317c06d424ca5c7300f937e24cc5))
* add waitUntil and centralSnapshotsUrl to Maven publishing configuration ([4c2660e](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/4c2660e98bf1e810c65abdf7f44a453705d51a18))
* skip maven-deploy-plugin globally ([ca0b994](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/ca0b994d640fe5bc06e0775c7f5ad04c2f460c17))
* skip maven-deploy-plugin under the release profile ([6b95b1a](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/6b95b1a47d6aea689df866598510111716bcac1f))
* update Maven configuration for GPG passphrase and distribution management ([55d5db9](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/55d5db9a308ca6cd5f651e6d157e601b3fa07dd1))
* update Maven configuration for GPG signing and central publishing ([9f14716](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/9f147160db127ac003ab3d6e8edf13a42a779476))
* update Maven configuration to replace completely maven-deploy-plugin with central-publishing-maven-plugin ([90d1723](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/90d17231db1a3579c29a943c48acdce70da36008))
* update SCM section for better tag formatting ([cc4d46f](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/cc4d46f741c8b36cf3305662b94f7b7ca48df217))

### General maintenance

* add license ([26d844a](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/26d844a0b43025aa0333b83262df9fa2bd59c1cc))
* add readme ([35d4985](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/35d4985f6585573984ed005a6f293f13dac4f2d4))
* **release:** 1.0.0 [skip ci] ([00c7721](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/00c772145c499122fb16c4aa8036beef9ed85b78))
* **release:** 1.0.0 [skip ci] ([98d21d4](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/98d21d41e5e6d612181698b94628053bcc7c474b))
* **release:** add configuration for semantic release and update .gitignore ([6f1f6dd](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/6f1f6dd05d12854cfd689675a78fc93322b17f36))
* setting next snapshot version [skip ci] ([17a14c4](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/17a14c40574c22067d52d73b0a3ab458efd60b1a))
* update gitignore ([470ca4c](https://github.com/Nanopublication/nanopub-testsuite-connector-java/commit/470ca4cffea31ab248a9b3198bf07a5ec28237a6))
