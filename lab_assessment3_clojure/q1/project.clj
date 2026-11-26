(defproject q1 "0.1.0-SNAPSHOT"
  :description "Sales Data Pipeline API"
  :url "https://example.com/FIXME"
  :license {:name "EPL-2.0 OR GPL-2.0-or-later WITH Classpath-exception-2.0"
            :url "https://www.eclipse.org/legal/epl-2.0/"}
  :dependencies [[org.clojure/clojure "1.12.2"]
                 [ring/ring-core "1.12.2"]
                 [ring/ring-jetty-adapter "1.11.0"]
                 [org.clojure/data.json "2.5.0"]
                 [org.xerial/sqlite-jdbc "3.46.1.0"]]
  :main q1.core
  :target-path "target/%s"
  :profiles {:uberjar {:aot :all
                       :jvm-opts ["-Dclojure.compiler.direct-linking=true"]}})
