{:user {:dependencies [[org.clojure/clojure "1.12.8"]
                       ;; https://github.com/liquidz/antq
                       [com.github.liquidz/antq "2.11.1276"]
                       ;; https://mvnrepository.com/artifact/org.slf4j/slf4j-api
                       [org.slf4j/slf4j-api "2.0.20"]
                       [org.slf4j/slf4j-simple "2.0.20"]]
        
        :aliases {"outdated" ["run" "-m" "antq.core"]}}
 
 :repl {;; https://github.com/nrepl/nREPL
        :dependencies [[org.clojure/clojure "1.12.8"]
                       [nrepl/nrepl "1.8.0"]]

        ;; https://github.com/clojure-emacs
        :plugins [[cider/cider-nrepl "0.65.1"]
                  [cider/orchard "0.51.0"]
                  [refactor-nrepl/refactor-nrepl "3.16.0"]]

        :jvm-opts ["--enable-native-access=ALL-UNNAMED"]}}
