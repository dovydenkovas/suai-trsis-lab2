var API_ROOT = "http://localhost:8080";

(function () {
  "use strict";
  angular.module("libraryApp", []).controller("MainCtrl", [
    "$http",
    "$q",
    function ($http, $q) {
      var vm = this;
      vm.books = [];
      vm.users = {}; // id: user
      vm.loading = false;
      vm.error = null;
      vm.userId = null;
      vm.newBook = { title: "", author: "" };

      vm.loadBooks = function () {
        vm.loading = true;
        vm.error = null;
        $http
          .get(API_ROOT + "/books")
          .then(function (resp) {
            vm.books = resp.data || [];

            var ids = [];
            vm.books.forEach(function (b) {
              if (b.reservedBy && !vm.users[b.reservedBy]) {
                ids.push(b.reservedBy);
              }
            });

            if (ids.length > 0) {
              var promises = ids.map(function (id) {
                return $http
                  .get(API_ROOT + "/users/?userId=" + id)
                  .then(function (r) {
                    vm.users[id] = r.data || { id: id, name: "#" + id };
                  })
                  .catch(function () {
                    vm.users[id] = { id: id, name: "#" + id };
                  });
              });

              // wait for all user fetches but don't block UI on failure
              $q.all(promises).finally(function () {
                // nothing extra
              });
            }
          })
          .catch(function (err) {
            vm.error = "Не удалось загрузить книги";
          })
          .finally(function () {
            vm.loading = false;
          });
      };

      vm.addBook = function () {
        if (!vm.newBook.title || !vm.newBook.author) return;
        vm.error = null;
        $http
          .post(API_ROOT + "/books", vm.newBook)
          .then(function (resp) {
            vm.newBook = { title: "", author: "" };
            vm.loadBooks();
          })
          .catch(function (err) {
            vm.error = "Ошибка при добавлении книги";
          });
      };

      vm.deleteBook = function (id) {
        if (!confirm("Удалить книгу #" + id + "?")) return;
        vm.error = null;
        $http
          .delete(API_ROOT + "/books/" + id)
          .then(function () {
            vm.loadBooks();
          })
          .catch(function (err) {
            vm.error = "Ошибка при удалении книги";
          });
      };

      vm.reserve = function (id) {
        if (!vm.userId) {
          vm.error = "Укажите User ID";
          return;
        }
        vm.error = null;
        $http
          .post(API_ROOT + "/reserve/" + id, { userId: Number(vm.userId) })
          .then(function (resp) {
            vm.loadBooks();
          })
          .catch(function (err) {
            var msg =
              err && err.data && err.data.message
                ? err.data.message
                : "Ошибка при резервировании";
            vm.error = msg;
          });
      };

      vm.cancelReservation = function (id) {
        if (!vm.userId) {
          vm.error = "Укажите User ID";
          return;
        }
        vm.error = null;
        $http({
          method: "DELETE",
          url: API_ROOT + "/reserve/" + id,
          data: { userId: Number(vm.userId) },
          headers: { "Content-Type": "application/json" },
        })
          .then(function (resp) {
            vm.loadBooks();
          })
          .catch(function (err) {
            var msg =
              err && err.data && err.data.message
                ? err.data.message
                : "Ошибка при возврате";
            vm.error = msg;
          });
      };

      vm.loadBooks();
    },
  ]);
})();
