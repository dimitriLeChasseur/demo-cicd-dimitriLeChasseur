## TP 07

| Run     | Heure | Durée | Lien du run |
| ------- | ----- | ----- | ----------- |
| prévu   | 11:03 | 45s   | —           |
| 1er run | 11:18 | 24s   | https://github.com/dimitriLeChasseur/demo-cicd-dimitriLeChasseur/commit/9a61436e6ee736a32793819ceb8ff753946f6f13   |
| 2e run  | 11:20 | 22s   | https://github.com/dimitriLeChasseur/demo-cicd-dimitriLeChasseur/commit/9a61436e6ee736a32793819ceb8ff753946f6f13   |



-1er run : Run actions/setup-java@v4
Warning: setup-java v4 is deprecated and will no longer receive updates. Please migrate to actions/setup-java@v5.
Installed distributions
Creating settings.xml with server-id: github
Writing to /home/runner/.m2/settings.xml
maven cache is not found

-2e run: Run actions/setup-java@v4
Warning: setup-java v4 is deprecated and will no longer receive updates. Please migrate to actions/setup-java@v5.
Installed distributions
Creating settings.xml with server-id: github
Writing to /home/runner/.m2/settings.xml
Cache hit for: setup-java-Linux-x64-maven-d487742443d557c93d7fb93a80484cbf4450c57ce808688bc68ea41629cddc6f
(node:2896) [DEP0169] DeprecationWarning: `url.parse()` behavior is not standardized and prone to errors that have security implications. Use the WHATWG URL API instead. CVEs are not issued for `url.parse()` vulnerabilities.
Received 19700822 of 23895126 (82.4%), 18.8 MBs/sec
Received 23895126 of 23895126 (100.0%), 20.4 MBs/sec
Cache Size: ~23 MB (23895126 B)
/usr/bin/tar -xf /home/runner/work/_temp/0882ef35-0690-42f2-bcf2-05e6bc80ecf1/cache.tzst -P -C /home/runner/work/demo-cicd-dimitriLeChasseur/demo-cicd-dimitriLeChasseur --use-compress-program unzstd
Cache restored successfully
Cache restored from key: setup-java-Linux-x64-maven-d487742443d557c93d7fb93a80484cbf4450c57ce808688bc68ea41629cddc6f

-cause : Le 1er run télécharge les dépendances Maven depuis Maven Central et remplit le cache et le 2e run restaure directement l'archive 

### Étape 3 — Matrice JDK
- Prédiction : Seule la branche "build (25)" compilera car le compilateur JDK 21 de "build (21"` ne supporte pas"--release 25"

- [ERROR] Failed to execute goal org.apache.maven.plugins:maven-compiler-plugin:3.15.0:compile (default-compile) on project demo-cicd: Fatal error compiling: error: release version 25 not supported -> [Help 1]
[ERROR] 
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR] 
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoExecutionException
Error: Process completed with exit code 1.

### Étape 4 - prédiction

je pense le job sera vert et la section Artifacts du run n'affichera aucun artifact

--- sans modifications ---
Run actions/upload-artifact@v7
With the provided path, there will be 1 file uploaded
Artifact name is valid!
Root directory input is valid!
Uploading artifact: demo-cicd-jar.zip
Beginning upload of artifact content to blob storage
Uploaded bytes 1823810
Finished uploading artifact content to blob storage!
SHA256 digest of uploaded artifact is 533b07e330f3d2925ebf1fe462e5485e15e6f7dbfa8fb4d1a50322e26905b769
Finalizing artifact upload
Artifact demo-cicd-jar successfully finalized. Artifact ID 16895985559
Artifact demo-cicd-jar has been successfully uploaded! Final size is 1823810 bytes. Artifact ID is 16895985559
Artifact download URL: https://github.com/dimitriLeChasseur/demo-cicd-dimitriLeChasseur/actions/runs/49520604431/artifacts/16895985559


--- retirer if-no-files-found: error et changer le path	--- 
Run actions/upload-artifact@v7
Warning: No files were found with the provided path: brrrrrrrrrrrr/*.jar. No artifacts will be uploaded.

--- retirer if-no-files-found: error et mettre un path pas bon ---
https://github.com/dimitriLeChasseur/demo-cicd-dimitriLeChasseur/commit/edf5803cf3bfb5568aca74a1485d07dacbfebb64
pas de lancement de job failure directe


--- bon path fonctionnel ---
https://github.com/dimitriLeChasseur/demo-cicd-dimitriLeChasseur/commit/865f30ed392976f9f5866204b32a9590b5b47198
Vérif bonne



## TP 08
- prédiction : le build passe  au dessus de 80 % meme si l'absence de test explicite sur "nextPatch()" car je pense que le reste de "Version" est déjà testé
[WARNING] Rule violated for class org.sebsy.cicd.Version: instructions covered ratio is 0.67, but expected minimum is 0.80

nextPatch() n'est appelée par aucun test et que certaines branche de Version/parse comme les nombres négatifs oo le format non numérique

erreur avec spotbug : [ERROR] High: Comparison of String parameter using == or != in org.sebsy.cicd.Version.parse(String) [org.sebsy.cicd.Version] At Version.java:[line 21] ES_COMPARING_PARAMETER_STRING_WITH_EQ


une fois la pr ouvert :
[ERROR] High: Comparison of String parameter using == or != in org.sebsy.cicd.Version.parse(String) [org.sebsy.cicd.Version] At Version.java:[line 21] ES_COMPARING_PARAMETER_STRING_WITH_EQ

La règle reproche de comparer un String avec un ==  au lieu de .equals() qui compare la valeur textuelle
les liens :
- https://github.com/dimitriLeChasseur/demo-cicd-dimitriLeChasseur/actions/runs/50058690240/job/154323518899?pr=2
- https://github.com/dimitriLeChasseur/demo-cicd-dimitriLeChasseur/actions/runs/50058690240/job/154323519637?pr=2


-- etape 5 --
pr fail :

Run dorny/test-reporter@d1b5dff021aa968b288b02285a8bf47471c5928a
Action was triggered by pull_request: using SHA from head of source branch
Check runs will be created with SHA=ea7458e8605e7bfc0477ed1c3c3578c62f1c1904
Listing all files tracked by git
Found 9 files tracked by GitHub
Using test report parser 'java-junit'
Creating test report Tests (JDK 21)
Error: Failed test were found and 'fail-on-error' option is set to true
